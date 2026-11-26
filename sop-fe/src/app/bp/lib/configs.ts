import {
  ArrowUpFromLine,
  ArrowUpToLine,
  ChevronDown,
  ChevronUp,
  Equal,
  Heading1,
  Heading2,
  Heading3,
  Heart,
  HeartMinus,
  HeartPlus,
  HeartPulse,
} from "lucide-react";
import { type BPCreate, bpCreateSchema } from "@/app/bp/lib/types";
import { isNumber } from "@/app/bp/lib/utils";

export const BP_LEVEL = [
  {
    bgColor: "bg-blue-500",
    dbpLimit: 60,
    icon: ChevronDown,
    sbpLimit: 90,
    text: "bpLevel.low",
    textColor: "text-blue-500",
  },
  {
    bgColor: "bg-green-500",
    dbpLimit: 80,
    icon: Equal,
    sbpLimit: 120,
    text: "bpLevel.normal",
    textColor: "text-green-500",
  },
  {
    bgColor: "bg-yellow-500",
    dbpLimit: 90,
    icon: ChevronUp,
    sbpLimit: 140,
    text: "bpLevel.elevated",
    textColor: "text-yellow-500",
  },
  {
    bgColor: "bg-orange-500",
    dbpLimit: 100,
    icon: Heading1,
    sbpLimit: 160,
    text: "bpLevel.high",
    textColor: "text-orange-500",
  },
  {
    bgColor: "bg-rose-500",
    dbpLimit: 110,
    icon: Heading2,
    sbpLimit: 180,
    text: "bpLevel.veryHigh",
    textColor: "text-rose-500",
  },
  {
    bgColor: "bg-red-500",
    dbpLimit: Infinity,
    icon: Heading3,
    sbpLimit: Infinity,
    text: "bpLevel.severe",
    textColor: "text-red-500",
  },
];

export const HR_LEVEL = [
  {
    bgColor: "bg-blue-500",
    icon: HeartMinus,
    limit: 60,
    text: "hrLevel.low",
    textColor: "text-blue-500",
  },
  {
    bgColor: "bg-green-500",
    icon: Heart,
    limit: 80,
    text: "hrLevel.normal",
    textColor: "text-green-500",
  },
  {
    bgColor: "bg-yellow-500",
    icon: HeartPulse,
    limit: 100,
    text: "hrLevel.elevated",
    textColor: "text-yellow-500",
  },
  {
    bgColor: "bg-red-500",
    icon: HeartPlus,
    limit: Infinity,
    text: "hrLevel.high",
    textColor: "text-red-500",
  },
];

export const IDH_LEVEL = {
  bgColor: "bg-stone-500",
  dbpLimit: 90,
  icon: ArrowUpToLine,
  sbpLimit: 140,
  text: "bpLevel.idh",
  textColor: "text-stone-500",
};

export const ISH_LEVEL = {
  bgColor: "bg-gray-500",
  dbpLimit: 90,
  icon: ArrowUpFromLine,
  sbpLimit: 140,
  text: "bpLevel.ish",
  textColor: "text-gray-500",
};

export const NUMBER_FIELDS = Object.entries(bpCreateSchema.shape)
  .filter(([, schema]) => isNumber(schema))
  .map(([key]) => key) as (keyof BPCreate)[];
