"""Flat-file merchant store (DEMO DATA). Shared by onboarding and billing export."""
import csv, os

DATA = os.path.join(os.path.dirname(__file__), "data", "merchants.csv")
FIELDS = ["merchant_id", "legal_name", "mcc", "country", "status"]


def load():
    with open(DATA, newline="") as f:
        return list(csv.DictReader(f))


def exists(legal_name: str, country: str) -> bool:
    return any(m["legal_name"].strip().lower() == legal_name.strip().lower()
               and m["country"] == country for m in load())


def next_id() -> str:
    ids = [int(m["merchant_id"][3:]) for m in load()]
    return f"IPG{max(ids) + 1:07d}"
