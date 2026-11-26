"use client";

import CellBP from "@/app/bp/components/CellBP";
import CellHR from "@/app/bp/components/CellHR";
import type { BP } from "@/app/bp/lib/types";
import { createAppColumnHelper } from "@/app/hooks/useTable";

const columnHelper = createAppColumnHelper<BP>();

export const columns = columnHelper.columns([
  columnHelper.display({
    cell: ({ cell }) => <cell.CellSelect />,
    enableHiding: false,
    enableResizing: false,
    enableSorting: false,
    header: ({ header }) => <header.HeaderSelect />,
    id: "select",
    size: 36,
  }),
  columnHelper.accessor("createdAt", {
    cell: ({ cell }) => <cell.CellDate />,
    header: ({ header }) => <header.HeaderContent />,
    minSize: 116,
  }),
  columnHelper.accessor("sbp", {
    cell: (info) => (
      <CellBP
        axis="sbp"
        dbp={info.row.original.dbp}
        sbp={info.row.original.sbp}
      />
    ),
    header: ({ header }) => <header.HeaderContent />,
    minSize: 116,
  }),
  columnHelper.accessor("dbp", {
    cell: (info) => (
      <CellBP
        axis="dbp"
        dbp={info.row.original.dbp}
        sbp={info.row.original.sbp}
      />
    ),
    header: ({ header }) => <header.HeaderContent />,
    minSize: 116,
  }),
  columnHelper.accessor("hr", {
    cell: (info) => <CellHR hr={info.row.original.hr} />,
    header: ({ header }) => <header.HeaderContent />,
    minSize: 116,
  }),
  columnHelper.display({
    cell: ({ cell }) => <cell.CellActions />,
    enableHiding: false,
    enableResizing: false,
    enableSorting: false,
    header: ({ header }) => <header.HeaderSettings />,
    id: "actions",
    size: 36,
  }),
]);
