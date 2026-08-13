"use client";

import { useState } from "react";

import { ErrorBanner } from "@/components/features/ErrorBanner";
import { FeaturesList } from "@/components/features/FeaturesList";
import { FeaturesToolbar } from "@/components/features/FeaturesToolbar";
import { RolledUpRoleCard } from "@/components/features/RolledUpRoleCard";
import { useFeatures } from "@/hooks/useFeatures";
import { usePresentedFeatures } from "@/hooks/usePresentedFeatures";
import { useRollup } from "@/hooks/useRollup";
import type { Role } from "@/lib/types";

export function FeaturesPanel() {
  const [role, setRole] = useState<Role>("USER");
  const [search, setSearch] = useState("");

  const { features, loading, error: featuresError } = useFeatures(role);
  const { presentedFeatures } = usePresentedFeatures(features, search);
  const {
    rolledUpRole,
    uniqueRoles,
    rollingUp,
    error: rollupError,
  } = useRollup(presentedFeatures);

  const error = featuresError ?? rollupError;

  return (
    <section className="flex w-full max-w-2xl flex-col gap-8">
      <FeaturesToolbar
        role={role}
        search={search}
        onRoleChange={setRole}
        onSearchChange={setSearch}
      />

      <RolledUpRoleCard
        rolledUpRole={rolledUpRole}
        uniqueRoles={uniqueRoles}
        loading={loading || rollingUp}
      />

      <ErrorBanner message={error} />

      <FeaturesList
        features={presentedFeatures}
        loading={loading}
        error={error}
      />
    </section>
  );
}
