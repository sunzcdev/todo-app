import { watch } from 'vue'
import { useTheme as useVuetifyTheme } from 'vuetify'
import { useUiStore } from '@/stores/ui'

export function useTheme() {
  const uiStore = useUiStore()
  const vuetifyTheme = useVuetifyTheme()

  // Sync uiStore theme to Vuetify
  watch(
    () => uiStore.theme,
    (val) => {
      vuetifyTheme.global.name.value = val
    },
    { immediate: true }
  )

  return { theme: uiStore.theme, toggleTheme: uiStore.toggleTheme }
}
