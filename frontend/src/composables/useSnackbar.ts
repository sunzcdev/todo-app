import { useUiStore } from '@/stores/ui'

export function useSnackbar() {
  const uiStore = useUiStore()
  return { notify: uiStore.notify.bind(uiStore) }
}
