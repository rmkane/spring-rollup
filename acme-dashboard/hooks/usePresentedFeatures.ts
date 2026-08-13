"use client";

import { useMemo } from "react";

import { useDebounce } from "@/hooks/useDebounce";
import { filterFeatures } from "@/lib/api";
import type { Feature } from "@/lib/types";

type UsePresentedFeaturesResult = {
  search: string;
  debouncedSearch: string;
  presentedFeatures: Feature[];
};

export function usePresentedFeatures(
  features: Feature[],
  search: string,
  debounceMs = 250,
): UsePresentedFeaturesResult {
  const debouncedSearch = useDebounce(search, debounceMs);

  const presentedFeatures = useMemo(
    () => filterFeatures(features, debouncedSearch),
    [features, debouncedSearch],
  );

  return { search, debouncedSearch, presentedFeatures };
}
