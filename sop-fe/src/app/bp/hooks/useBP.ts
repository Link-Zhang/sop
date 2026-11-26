"use client";

import { v7 as uuid } from "uuid";
import {
  type BP,
  type BPCreate,
  type BPUpdate,
  bpCreateSchema,
  bpUpdateSchema,
} from "@/app/bp/lib/types";
import useCreateMutation from "@/app/hooks/useCreateMutation";
import useDeleteMutation from "@/app/hooks/useDeleteMutation";
import useReadMutation from "@/app/hooks/useReadMutation";
import useUpdateMutation from "@/app/hooks/useUpdateMutation";
import { API_BP } from "@/app/lib/configs";

export default function useBP() {
  const createMutation = useCreateMutation<BP>(API_BP);
  const readMutation = useReadMutation<BP[]>(API_BP);
  const updateMutation = useUpdateMutation<BP>(API_BP);
  const deleteMutation = useDeleteMutation<BP>(API_BP);

  const createBP = (input: BPCreate) => {
    const creates = bpCreateSchema.parse(input);
    const item: BP = {
      id: `temp-${uuid()}`,
      sbp: creates.sbp,
      dbp: creates.dbp,
      hr: creates.hr,
      createdAt: new Date().toISOString(),
    };
    createMutation.mutate({ item });
  };

  const readBP = () => {
    readMutation.mutate();
  };

  const updateBP = (id: string, input: BPUpdate) => {
    const updates = bpUpdateSchema.parse(input);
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
