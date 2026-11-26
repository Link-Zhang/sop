import https from "node:https";
import axios, { type AxiosError } from "axios";
import i18n from "i18next";
import {
  DATE_OPTIONS,
  LANGUAGES,
  NS,
  PAGE_SIZES,
  THEMES,
  UTC_DATE_REGEX,
} from "@/app/lib/configs";
import type { SearchableRow } from "@/app/lib/types";

const client = axios.create({
  headers: {
    "Content-Type": "application/json",
  },
  httpsAgent: new https.Agent({
    rejectUnauthorized: false,
  }),
  timeout: 10000,
});

export const fetcher = {
  post: <T, D = unknown>(url: string, data?: D) =>
    client.post<T>(url, data).then((res) => res.data),
  get: <T>(url: string) => client.get<T>(url).then((res) => res.data),
  patch: <T, D = unknown>(url: string, data?: D) =>
    client.patch<T>(url, data).then((res) => res.data),
  delete: <T>(url: string) => client.delete<T>(url).then((res) => res.data),
};

export const formatDate = (
  date: string | Date,
  language: string,
  options: Intl.DateTimeFormatOptions = DATE_OPTIONS,
): string => {
  const locale =
    LANGUAGES.find((item) => item.code === language)?.locale ??
    LANGUAGE_DEFAULT_LOCALE;
  return new Intl.DateTimeFormat(locale, options).format(new Date(date));
};

export const globalFilterFn = (
  row: SearchableRow,
  columnId: string,
  filterValue: unknown,
) => {
  const keyword = String(filterValue ?? "")
    .trim()
    .toLowerCase();
  if (!keyword) return true;
  const value = row.getValue(columnId);
  if (value == null || value === "") return false;
  const text =
    typeof value === "string" && UTC_DATE_REGEX.test(value)
      ? String(
          formatDate(new Date(value), i18n.language, {
            ...DATE_OPTIONS,
            year: "numeric",
          }),
        )
      : String(value);
  return text.toLowerCase().includes(keyword);
};

export const isActive = (pathname: string, value: string) =>
  value === "/" ? pathname === "/" : `${pathname}/`.startsWith(value);

export const makeKeys = (n: number) =>
  Array.from({ length: n }, () => Math.random().toString(36).slice(2));

export const LANGUAGE_CODES = LANGUAGES.map((lang) => lang.code);

export const LANGUAGE_DEFAULT_CODE = LANGUAGES[1].code;

export const LANGUAGE_DEFAULT_LOCALE = LANGUAGES[1].locale;

export const NS_DEFAULT = [NS[0], NS[1]] as const;

export const PAGE_SIZE_DEFAULT = PAGE_SIZES[1];
export const retryHandler = (failureCount: number, error: unknown) => {
  const status = (error as AxiosError).response?.status;
  if (status && 400 <= status && status < 500) return false;
  return failureCount <= 2;
};

export const THEME_DEFAULT_ICON = THEMES[0].icon;

export const THEME_DEFAULT_MODE = THEMES[0].mode;

export const THEME_MODES = THEMES.map((t) => t.mode);
