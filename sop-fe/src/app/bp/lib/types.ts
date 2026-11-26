import { z } from "zod";
import { isNumber } from "@/app/bp/lib/utils";

export const bpSchema = z.object({
  id: z.uuidv7(),
  sbp: z.number().min(1).max(299),
  dbp: z.number().min(1).max(299),
  hr: z.number().min(40).max(180),
  createdAt: z.iso.datetime(),
});

export type BP = z.infer<typeof bpSchema>;

export const bpCreateSchema = bpSchema.omit({ id: true, createdAt: true });

export type BPCreate = z.input<typeof bpCreateSchema>;

export const bpUpdateSchema = bpCreateSchema.partial();

export type BPUpdate = z.infer<typeof bpUpdateSchema>;

export const bpFormSchema = bpCreateSchema.refine(
  (data) => data.dbp < data.sbp,
  {
    message: "table.field.lt",
    path: ["dbp"],
  },
);

export type BPForm = z.infer<typeof bpFormSchema>;

export type BPRecord = Partial<BPForm> & { id?: string };

export const NUMBER_FIELDS = Object.entries(bpFormSchema.shape)
  .filter(([, schema]) => isNumber(schema))
  .map(([key]) => key) as (keyof BPForm)[];
