"use client";

import { ROLES, type Role } from "@/lib/types";

type FeaturesToolbarProps = {
  role: Role;
  search: string;
  onRoleChange: (role: Role) => void;
  onSearchChange: (search: string) => void;
};

export function FeaturesToolbar({
  role,
  search,
  onRoleChange,
  onSearchChange,
}: FeaturesToolbarProps) {
  return (
    <header className="flex flex-col gap-4">
      <div className="flex flex-col gap-4 sm:flex-row sm:items-end sm:justify-between">
        <div className="flex flex-col gap-2">
          <p className="text-sm font-medium tracking-wide text-zinc-500 uppercase">
            Acme Dashboard
          </p>
          <h1 className="text-3xl font-semibold tracking-tight text-zinc-900">
            Features
          </h1>
          <p className="text-sm text-zinc-600">
            All features load for the selected role; search is debounced and
            filters client-side. Rollup uses the presented list.
          </p>
        </div>

        <label className="flex flex-col gap-1.5 text-sm text-zinc-700">
          Role
          <select
            className="min-w-48 rounded-md border border-zinc-300 bg-white px-3 py-2 text-sm text-zinc-900 outline-none focus:border-zinc-500"
            value={role}
            onChange={(event) => onRoleChange(event.target.value as Role)}
          >
            {ROLES.map((value) => (
              <option key={value} value={value}>
                {value}
              </option>
            ))}
          </select>
        </label>
      </div>

      <label className="flex flex-col gap-1.5 text-sm text-zinc-700">
        Search
        <input
          type="search"
          value={search}
          onChange={(event) => onSearchChange(event.target.value)}
          placeholder="Filter by feature name…"
          className="rounded-md border border-zinc-300 bg-white px-3 py-2 text-sm text-zinc-900 outline-none focus:border-zinc-500"
        />
      </label>
    </header>
  );
}
