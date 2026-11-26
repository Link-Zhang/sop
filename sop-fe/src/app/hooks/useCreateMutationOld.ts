"use client";

import {
  type QueryKey,
  useMutation,
  useQueryClient,
} from "@tanstack/react-query";
import { useTranslation } from "react-i18next";
import { toast } from "sonner";
import { fetcher } from "@/app/lib/utils";

export default function useCreateMutationOld<T extends { id: string }>(
  url: string,
  queryKey: QueryKey = [url],
) {
  const queryClient = useQueryClient();
  const { t } = useTranslation();

  return useMutation({
    mutationFn: ({ item }: { item: T }) =>
      toast
        .promise(fetcher.post<T>(url, item), {
          error: t("create.error"),
          loading: t("create.loading"),
          success: t("create.success"),
        })
        .unwrap(),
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
