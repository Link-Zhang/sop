import z from "zod";
import { BP_LEVEL, HR_LEVEL, IDH_LEVEL, ISH_LEVEL } from "@/app/bp/lib/configs";
import type { BPAxis, BPLevel } from "@/app/bp/lib/types";

export function getBPLevel(axis: BPAxis, dbp: number, sbp: number) {
  const isIDH = dbp >= IDH_LEVEL.dbpLimit && sbp < IDH_LEVEL.sbpLimit;
  const isISH = dbp < ISH_LEVEL.dbpLimit && sbp >= ISH_LEVEL.sbpLimit;
  const dbpResult = isIDH ? IDH_LEVEL : getLevel(dbp, "dbpLimit");
  const sbpResult = isISH ? ISH_LEVEL : getLevel(sbp, "sbpLimit");
  if (axis === "dbp") return dbpResult;
  if (axis === "sbp") return sbpResult;
  return getIndex(dbpResult) >= getIndex(sbpResult) ? dbpResult : sbpResult;
}

export function getHRLevel(hr: number) {
  return HR_LEVEL.find((l) => hr < l.limit) ?? HR_LEVEL[HR_LEVEL.length - 1];
}

function getIndex(l: BPLevel) {
  return l === IDH_LEVEL || l === ISH_LEVEL
    ? BP_LEVEL.length
    : BP_LEVEL.indexOf(l as (typeof BP_LEVEL)[number]);
}

function getLevel(v: number, key: "dbpLimit" | "sbpLimit") {
  return BP_LEVEL.find((l) => v < l[key]) ?? BP_LEVEL[BP_LEVEL.length - 1];
}

export function isNumber(schema: z.ZodType) {
  return unwrap(schema) instanceof z.ZodNumber;
}

export function numberScope(schema: z.ZodType) {
  const checks =
    (unwrap(schema) as { _zod?: { def?: { checks?: unknown[] } } })._zod?.def
      ?.checks ?? [];
  const scope: { max?: number; min?: number } = {};
  for (const c of checks) {
    const d =
      (c as { _zod?: { def?: { check?: string; value?: number } } })._zod
        ?.def ?? (c as { check?: string; value?: number });
    if (d.check === "less_than") scope.max = d.value;
    if (d.check === "greater_than") scope.min = d.value;
  }
  return scope;
}

function unwrap(schema: z.ZodType) {
  let s: z.core.$ZodType = schema;
  while (s instanceof z.ZodOptional || s instanceof z.ZodNullable) {
    s = s.unwrap();
  }
  return s;
}
