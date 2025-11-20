// src/store/index.ts
import { create } from 'zustand';
import { devtools } from 'zustand/middleware';
import { StoreState } from './types';
import { createKESGSlice } from './slices/kESG';
import { createESRSSlice } from './slices/esrs';
import { createGRISlice } from './slices/gri';
import { createRewriteSlice } from './slices/rewrite';
import { createChatbotSlice } from './slices/chatbot';
import { createRealtimeSlice } from './slices/realtime';
// 향후 추가될 에이전트
// import { createNewAgentSlice } from './slices/newAgent';

export const useStore = create<StoreState>()(
  devtools(
    (...a) => ({
      kESG: createKESGSlice(...a),
      esrs: createESRSSlice(...a),
      gri: createGRISlice(...a),
      rewrite: createRewriteSlice(...a),
      chatbot: createChatbotSlice(...a),
      realtime: createRealtimeSlice(...a),
      // 향후 추가될 에이전트
      // newAgent: createNewAgentSlice(...a),
    }),
    { name: 'AppStore' }
  )
);

