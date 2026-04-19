<template>
  <v-dialog
    :model-value="modelValue"
    max-width="440"
    @update:model-value="emit('update:modelValue', $event)"
  >
    <v-card>
      <v-card-title class="pa-4 pb-2">
        {{ tag ? '编辑标签' : '新建标签' }}
      </v-card-title>

      <v-divider />

      <v-card-text class="pa-4">
        <v-form ref="formRef" @submit.prevent="handleSubmit">
          <v-text-field
            v-model="form.name"
            label="标签名称 *"
            :rules="[v => !!v?.trim() || '名称不能为空', v => v.length <= 30 || '名称最多30字符']"
            counter="30"
            class="mb-4"
            autofocus
          />
          <ColorPicker v-model="form.color" />
        </v-form>
      </v-card-text>

      <v-divider />

      <v-card-actions class="pa-4">
        <v-spacer />
        <v-btn variant="text" @click="emit('update:modelValue', false)">取消</v-btn>
        <v-btn color="primary" :loading="submitting" @click="handleSubmit">
          {{ tag ? '保存' : '创建' }}
        </v-btn>
      </v-card-actions>
    </v-card>
  </v-dialog>
</template>

<script setup lang="ts">
import { ref, reactive, watch } from 'vue'
import type { TagDto } from '@/types/tag'
import { useTagsStore } from '@/stores/tags'
import { useUiStore } from '@/stores/ui'
import { MD3_COLORS } from '@/utils/color'
import ColorPicker from '@/components/common/ColorPicker.vue'

const props = defineProps<{
  modelValue: boolean
  tag?: TagDto | null
}>()

const emit = defineEmits<{
  'update:modelValue': [value: boolean]
}>()

const tagsStore = useTagsStore()
const uiStore = useUiStore()

const formRef = ref()
const submitting = ref(false)
const form = reactive({ name: '', color: MD3_COLORS[1] })

watch(() => props.modelValue, (open) => {
  if (open) {
    form.name = props.tag?.name ?? ''
    form.color = props.tag?.color ?? MD3_COLORS[1]
  }
})

async function handleSubmit() {
  const { valid } = await formRef.value?.validate()
  if (!valid) return
  submitting.value = true
  try {
    if (props.tag) {
      await tagsStore.update(props.tag.id, { name: form.name, color: form.color })
    } else {
      await tagsStore.create({ name: form.name, color: form.color })
    }
    emit('update:modelValue', false)
  } catch (e) {
    uiStore.notify('操作失败，请重试', 'error')
  } finally {
    submitting.value = false
  }
}
</script>
