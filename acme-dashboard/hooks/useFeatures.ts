"use client";

import { useEffect, useState } from "react";

import { fetchFeatures } from "@/lib/api";
import type { Feature, Role } from "@/lib/types";

type UseFeaturesResult = {
  features: Feature[];
  loading: boolean;
  error: string | null;
};

export function useFeatures(role: Role): UseFeaturesResult {
  const [features, setFeatures] = useState<Feature[]>([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState<string | null>(null);

  useEffect(() => {
    let cancelled = false;

    async function load() {
      setLoading(true);
      setError(null);
      try {
        const data = await fetchFeatures(role);
        if (!cancelled) {
          setFeatures(data);
        }
      } catch (err) {
        if (!cancelled) {
          setFeatures([]);
          setError(
            err instanceof Error ? err.message : "Unable to load features",
          );
        }
      } finally {
        if (!cancelled) {
          setLoading(false);
        }
      }
    }

    void load();

    return () => {
      cancelled = true;
    };
  }, [role]);

  return { features, loading, error };
}
