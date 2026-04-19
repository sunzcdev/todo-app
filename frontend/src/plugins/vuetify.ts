import 'vuetify/styles'
import { createVuetify } from 'vuetify'
import { md3 } from 'vuetify/blueprints'
import '@mdi/font/css/materialdesignicons.css'

export default createVuetify({
  blueprint: md3,
  theme: {
    defaultTheme: 'light',
    themes: {
      light: {
        dark: false,
        colors: {
          primary: '#6750A4',
          secondary: '#625B71',
          surface: '#FFFBFE',
          background: '#FFFBFE',
          error: '#B3261E',
          success: '#198754',
          warning: '#FFB300',
          info: '#0288D1'
        }
      },
      dark: {
        dark: true,
        colors: {
          primary: '#D0BCFF',
          secondary: '#CCC2DC',
          surface: '#1C1B1F',
          background: '#1C1B1F',
          error: '#F2B8B5',
          success: '#75B798',
          warning: '#FFD180',
          info: '#4FC3F7'
        }
      }
    }
  },
  defaults: {
    VBtn: { variant: 'tonal', rounded: 'lg' },
    VCard: { rounded: 'lg', elevation: 1 },
    VTextField: { variant: 'outlined', density: 'comfortable' },
    VSelect: { variant: 'outlined', density: 'comfortable' },
    VAutocomplete: { variant: 'outlined', density: 'comfortable' },
    VTextarea: { variant: 'outlined', density: 'comfortable' }
  }
})
