"use client";

import { useEffect, useMemo, useState } from "react";

import { pluckNormalizedRoles, rollupRoles } from "@/lib/api";
import type { Feature, Role } from "@/lib/types";

type UseRollupResult = {
  rolledUpRole: Role | null;
  uniqueRoles: Role[];
  rollingUp: boolean;
  error: string | null;
};

export function useRollup(presentedFeatures: Feature[]): UseRollupResult {
  const uniqueRoles = useMemo(
    () => pluckNormalizedRoles(presentedFeatures),
    [presentedFeatures],
  );

  const [rolledUpRole, setRolledUpRole] = useState<Role | null>(null);
  const [rollingUp, setRollingUp] = useState(false);
  const [error, setError] = useState<string | null>(null);

  useEffect(() => {
    let cancelled = false;

    async function rollupPresented() {
      setRollingUp(true);
      setError(null);

      try {
        const rolledUp = await rollupRoles(uniqueRoles);
        if (!cancelled) {
          setRolledUpRole(rolledUp);
        }
      } catch (err) {
        if (!cancelled) {
          setRolledUpRole(null);
          setError(
            err instanceof Error ? err.message : "Unable to roll up roles",
          );
        }
      } finally {
        if (!cancelled) {
          setRollingUp(false);
        }
      }
    }

    void rollupPresented();

    return () => {
      cancelled = true;
    };
  }, [uniqueRoles]);

  return { rolledUpRole, uniqueRoles, rollingUp, error };
}
