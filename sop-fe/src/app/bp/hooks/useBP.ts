"use client";

import { v7 as uuid } from "uuid";
import type { BP } from "@/app/bp/lib/types";
import useCreateMutationOld from "@/app/hooks/useCreateMutationOld";
import useDeleteMutationOld from "@/app/hooks/useDeleteMutationOld";
import useReadMutationOld from "@/app/hooks/useReadMutationOld";
import useUpdateMutationOld from "@/app/hooks/useUpdateMutationOld";
import { API_BP } from "@/app/lib/configs";

export default function useBP() {
  const createMutation = useCreateMutationOld<BP>(API_BP);
  const readMutation = useReadMutationOld<BP[]>(API_BP);
  const updateMutation = useUpdateMutationOld<BP>(API_BP);
  const deleteMutation = useDeleteMutationOld<BP>(API_BP);

  const createBP = (sbp: number, dbp: number, hr: number) => {
    const item: BP = {
      id: uuid(),
      sbp: sbp,
      dbp: dbp,
      hr: hr,
      date: new Date().toISOString(),
    };
    createMutation.mutate({ item });
  };

  const readBP = () => {
    readMutation.mutate();
  };

  const updateBP = (id: string, updates: Omit<Partial<BP>, "id">) => {
    updateMutation.mutate({ id, updates });
  };

  const deleteBP = (id: string) => {
    deleteMutation.mutate({ id });
  };

  return {
    createBP,
    readBP,
    updateBP,
    deleteBP,
    isReading: readMutation.isPending,
  };
}
