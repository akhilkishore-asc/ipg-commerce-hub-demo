package com.demo.commercehub.checks;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

/** Finds the repo root (the folder that holds recorded-traffic/) from wherever the build runs. */
public final class RepoPaths {
    private RepoPaths() {}

    public static Path root() {
        Path p = Paths.get("").toAbsolutePath();
        while (p != null && !Files.isDirectory(p.resolve("recorded-traffic"))) p = p.getParent();
        if (p == null) throw new IllegalStateException("repo root with recorded-traffic/ not found");
        return p;
    }
}
