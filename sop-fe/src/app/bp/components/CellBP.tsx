"use client";

import { cn } from "cn";
import { useTranslation } from "react-i18next";
import type { BPAxis } from "@/app/bp/lib/types";
import { getBPLevel } from "@/app/bp/lib/utils";
import {
  Tooltip,
  TooltipContent,
  TooltipTrigger,
} from "@/shadcn/components/ui/tooltip";

export default function CellBP({
  axis,
  dbp,
  sbp,
}: {
  axis: BPAxis;
  dbp: number;
  sbp: number;
}) {
  const { t } = useTranslation("bp");
  const level = getBPLevel(axis, dbp, sbp);
  const Icon = level.icon;
  const value = axis === "dbp" ? dbp : axis === "sbp" ? sbp : `${sbp}/${dbp}`;

  return (
    <Tooltip>
      <TooltipTrigger
        render={
          <span className="align-middle gap-1.5 inline-flex items-center">
            <Icon className={cn("h-4 w-4", level.textColor)} />
            <span
              className={cn(
                "tabular-nums text-right",
                axis === "all" ? "min-w-[7ch]" : "min-w-[3ch]",
              )}
            >
              {value}
            </span>
          </span>
        }
      />
      <TooltipContent>
        <span className={level.textColor}>{t(level.text)}</span>
      </TooltipContent>
    </Tooltip>
  );
}
