export const hasValue = <T>(value: T | null | undefined): value is T => value != null;

export const isNotBlank = (value: string | null | undefined): boolean =>
  typeof value === 'string' && value.trim().length > 0;
