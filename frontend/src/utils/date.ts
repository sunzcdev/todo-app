import dayjs from 'dayjs'
import relativeTime from 'dayjs/plugin/relativeTime'
import 'dayjs/locale/zh-cn'

dayjs.extend(relativeTime)
dayjs.locale('zh-cn')

export const formatDate = (d?: string | null): string =>
  d ? dayjs(d).format('YYYY-MM-DD HH:mm') : '—'

export const formatDateShort = (d?: string | null): string =>
  d ? dayjs(d).format('MM-DD') : '—'

export const formatDateOnly = (d?: string | null): string =>
  d ? dayjs(d).format('YYYY-MM-DD') : '—'

export const fromNow = (d: string): string => dayjs(d).fromNow()

export const isOverdue = (d?: string | null): boolean =>
  d ? dayjs(d).isBefore(dayjs()) : false
