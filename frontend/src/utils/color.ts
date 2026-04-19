export const MD3_COLORS = [
  '#6750A4', '#B5838D', '#E07A5F', '#3D405B',
  '#81B29A', '#F2CC8F', '#118AB2', '#073B4C',
  '#FFB703', '#FB8500', '#8338EC', '#3A86FF'
]

export function contrastColor(hex: string): string {
  const r = parseInt(hex.slice(1, 3), 16)
  const g = parseInt(hex.slice(3, 5), 16)
  const b = parseInt(hex.slice(5, 7), 16)
  return (r * 299 + g * 587 + b * 114) / 1000 > 128 ? '#000000' : '#FFFFFF'
}
