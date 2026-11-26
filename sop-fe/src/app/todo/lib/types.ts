import { z } from "zod";

const todoSchema = z.object({
  id: z.uuidv7(),
  content: z.string().trim().min(1),
  done: z.boolean(),
  createdAt: z.iso.datetime(),
});

export const todoCreateSchema = todoSchema
  .pick({ content: true })
  .safeExtend({ done: z.boolean().default(false) });

export const todoUpdateSchema = todoSchema
  .omit({ id: true, createdAt: true })
  .partial();

export type Todo = z.infer<typeof todoSchema>;

export type TodoCreate = z.input<typeof todoCreateSchema>;

export type TodoUpdate = z.infer<typeof todoUpdateSchema>;
