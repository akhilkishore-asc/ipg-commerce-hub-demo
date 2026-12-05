package com.demo.commercehub.checks;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;

/**
 * "Tests trace to rules": every acceptance test must name the legacy rule it covers,
 * using @DisplayName("RULE-02: fuel merchants are high risk").
 */
public final class TraceCheck {

    public record Result(Set<String> rulesInLegacy, Set<String> covered, List<String> testsWithoutRule) {
        public Set<String> notCovered() {
            Set<String> s = new TreeSet<>(rulesInLegacy);
            s.removeAll(covered);
            return s;
        }
    }

    private static final Pattern RULE = Pattern.compile("RULE-\\d\\d");
    private static final Pattern TEST = Pattern.compile("@Test\\s*((?:@\\w+(?:\\([^)]*\\))?\\s*)*)void\\s+(\\w+)");
    private static final Pattern NAMED = Pattern.compile("@DisplayName\\(\"(RULE-\\d\\d)");

    private TraceCheck() {}

    public static Result run() {
        Path root = RepoPaths.root();
        Set<String> rules = new TreeSet<>();
        Set<String> covered = new TreeSet<>();
        List<String> bad = new ArrayList<>();
        try (Stream<Path> pli = Files.list(root.resolve("ipg-legacy/src"))) {
            for (Path p : pli.toList()) {
                Matcher m = RULE.matcher(Files.readString(p));
                while (m.find()) rules.add(m.group());
            }
            Path acc = root.resolve("commerce-hub/src/test/java/com/demo/commercehub/acceptance");
            if (Files.isDirectory(acc)) {
                try (Stream<Path> files = Files.list(acc)) {
                    for (Path p : files.filter(f -> f.toString().endsWith(".java")).toList()) {
                        Matcher t = TEST.matcher(Files.readString(p));
                        while (t.find()) {
                            Matcher n = NAMED.matcher(t.group(1));
                            if (n.find() && rules.contains(n.group(1))) covered.add(n.group(1));
                            else bad.add(p.getFileName() + "::" + t.group(2));
                        }
                    }
                }
            }
        } catch (IOException e) {
            throw new IllegalStateException(e);
        }
        return new Result(rules, covered, bad);
    }
}
