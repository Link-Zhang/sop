import { z } from "zod";
import type { BP_LEVEL, IDH_LEVEL, ISH_LEVEL } from "@/app/bp/lib/configs";

export const bpSchema = z.object({
  id: z.uuidv7(),
  sbp: z.number().min(1).max(299),
  dbp: z.number().min(1).max(299),
  hr: z.number().min(40).max(180),
  createdAt: z.iso.datetime(),
});

export const bpCreateSchema = bpSchema
  .omit({ id: true, createdAt: true })
  .refine((data) => data.dbp < data.sbp, {
    message: "table.field.lt",
    path: ["dbp"],
  });

export const bpUpdateSchema = bpSchema
  .omit({ id: true, createdAt: true })
  .partial();

export type BP = z.infer<typeof bpSchema>;

export type BPAxis = "all" | "dbp" | "sbp";

export type BPCreate = z.input<typeof bpCreateSchema>;

export type BPLevel =
  (typeof BP_LEVEL)[number] | typeof IDH_LEVEL | typeof ISH_LEVEL;

export type BPRecord = Partial<BPCreate> & { id?: string };

export type BPUpdate = z.infer<typeof bpUpdateSchema>;
