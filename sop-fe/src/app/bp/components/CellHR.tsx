"use client";

import { cn } from "cn";
import { useTranslation } from "react-i18next";
import { getHRLevel } from "@/app/bp/lib/utils";
import {
  Tooltip,
  TooltipContent,
  TooltipTrigger,
} from "@/shadcn/components/ui/tooltip";

export default function CellHR({ hr }: { hr: number }) {
  const { t } = useTranslation("bp");
  const level = getHRLevel(hr);
  const Icon = level.icon;

  return (
    <Tooltip>
      <TooltipTrigger
        render={
          <span className="align-middle gap-1.5 inline-flex items-center">
            <Icon className={cn("h-4 w-4 shrink-0", level.textColor)} />
            <span className="min-w-[3ch] tabular-nums text-right">{hr}</span>
          </span>
        }
      />
      <TooltipContent>
        <span className={level.textColor}>{t(level.text)}</span>
      </TooltipContent>
    </Tooltip>
  );
}
