import { z } from "zod";

const todoSchema = z.object({
  id: z.uuidv7(),
  content: z.string().trim().min(1),
  done: z.boolean(),
  createdAt: z.iso.datetime(),
});

export type Todo = z.infer<typeof todoSchema>;

export const todoCreateSchema = todoSchema
  .pick({ content: true })
  .safeExtend({ done: z.boolean().default(false) });

export type TodoCreate = z.input<typeof todoCreateSchema>;

export const todoUpdateSchema = todoSchema
  .pick({ content: true, done: true })
  .partial();

export type TodoUpdate = z.infer<typeof todoUpdateSchema>;
