"use client";

import type { Feature } from "@/lib/types";

type FeaturesListProps = {
  features: Feature[];
  loading: boolean;
  error: string | null;
};

export function FeaturesList({ features, loading, error }: FeaturesListProps) {
  return (
    <div className="overflow-hidden rounded-lg border border-zinc-200 bg-white">
      <div className="flex items-center justify-between border-b border-zinc-200 px-4 py-3">
        <span className="text-sm font-medium text-zinc-800">
          Visible features
        </span>
        <span className="text-xs text-zinc-500">
          {loading
            ? "Loading…"
            : `${features.length} result${features.length === 1 ? "" : "s"}`}
        </span>
      </div>

      {features.length === 0 && !loading && !error ? (
        <p className="px-4 py-8 text-sm text-zinc-500">
          No features match the current filters.
        </p>
      ) : (
        <ul className="divide-y divide-zinc-100">
          {features.map((feature) => (
            <li
              key={feature.id}
              className="flex items-center justify-between gap-4 px-4 py-3"
            >
              <div className="flex flex-col gap-0.5">
                <span className="font-medium text-zinc-900">{feature.name}</span>
                <span className="font-mono text-xs text-zinc-500">
                  id: {feature.id}
                </span>
              </div>
              <span className="rounded-full bg-zinc-100 px-2.5 py-1 text-xs font-medium text-zinc-700">
                {feature.role}
              </span>
            </li>
          ))}
        </ul>
      )}
    </div>
  );
}
