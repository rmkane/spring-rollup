"use client";

import type { Role } from "@/lib/types";

type RolledUpRoleCardProps = {
  rolledUpRole: Role | null;
  uniqueRoles: Role[];
  loading: boolean;
};

export function RolledUpRoleCard({
  rolledUpRole,
  uniqueRoles,
  loading,
}: RolledUpRoleCardProps) {
  return (
    <div className="rounded-lg border border-zinc-200 bg-white px-4 py-4">
      <p className="text-xs font-medium tracking-wide text-zinc-500 uppercase">
        Rolled-up role
      </p>
      <p className="mt-1 text-2xl font-semibold tracking-tight text-zinc-900">
        {loading ? "…" : (rolledUpRole ?? "—")}
      </p>
      {!loading && uniqueRoles.length > 0 ? (
        <p className="mt-2 text-xs text-zinc-500">
          From unique roles: {uniqueRoles.join(", ")}
        </p>
      ) : null}
    </div>
  );
}
