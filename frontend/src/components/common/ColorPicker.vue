<template>
  <div>
    <div class="text-caption text-medium-emphasis mb-2">选择颜色</div>
    <div class="d-flex flex-wrap gap-2 mb-3">
      <div
        v-for="color in MD3_COLORS"
        :key="color"
        class="color-swatch"
        :class="{ selected: modelValue === color }"
        :style="{
          width: '32px',
          height: '32px',
          backgroundColor: color,
          borderRadius: '50%',
          cursor: 'pointer',
          outline: modelValue === color ? `3px solid ${color}` : 'none',
          outlineOffset: '2px',
          transition: 'transform 0.15s ease',
          transform: modelValue === color ? 'scale(1.15)' : 'scale(1)'
        }"
        :title="color"
        @click="emit('update:modelValue', color)"
      />
    </div>
    <v-text-field
      :model-value="modelValue"
      label="自定义颜色 (Hex)"
      placeholder="#6750A4"
      density="compact"
      hide-details
      :rules="[v => /^#[0-9A-Fa-f]{6}$/.test(v) || '请输入有效的十六进制颜色']"
      @update:model-value="onCustomColor"
    >
      <template #prepend-inner>
        <div
          :style="{ width: '20px', height: '20px', borderRadius: '50%', backgroundColor: modelValue }"
        />
      </template>
    </v-text-field>
  </div>
</template>

<script setup lang="ts">
import { MD3_COLORS } from '@/utils/color'

const props = defineProps<{ modelValue: string }>()
const emit = defineEmits<{ 'update:modelValue': [value: string] }>()

function onCustomColor(val: string) {
  if (/^#[0-9A-Fa-f]{6}$/.test(val)) {
    emit('update:modelValue', val)
  }
}
</script>
