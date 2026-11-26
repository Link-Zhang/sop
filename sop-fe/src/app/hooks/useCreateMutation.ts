"use client";

import {
  type QueryKey,
  useMutation,
  useQueryClient,
} from "@tanstack/react-query";
import { useTranslation } from "react-i18next";
import { toast } from "sonner";
import { fetcher } from "@/app/lib/utils";

export default function useCreateMutation<
  T extends { id: string; createdAt: string },
>(url: string, queryKey: QueryKey = [url]) {
  const queryClient = useQueryClient();
  const { t } = useTranslation();

  type Payload = Omit<T, "id" | "createdAt">;

  return useMutation({
    mutationFn: ({ item }: { item: T }) => {
      const { id: _tempId, createdAt: _tempCreatedAt, ...payload } = item;
      return toast
        .promise(fetcher.post<T, Payload>(url, payload), {
          error: t("create.error"),
          loading: t("create.loading"),
          success: t("create.success"),
        })
        .unwrap();
    },
    onError: (_err, variables) => {
      queryClient.setQueryData(queryKey, (items: T[] = []) =>
        items.filter((item) => item.id !== variables.item.id),
      );
    },
    onMutate: async (variables) => {
      await queryClient.cancelQueries(
        { exact: true, queryKey },
        { silent: true },
      );
      queryClient.setQueryData(queryKey, (items: T[] = []) => [
        ...items,
        variables.item,
      ]);
    },
    onSuccess: (data, variables) =>
      queryClient.setQueryData(queryKey, (items: T[] = []) =>
        items.map((item) => (item.id === variables.item.id ? data : item)),
      ),
  });
}
