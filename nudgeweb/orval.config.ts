import { defineConfig } from 'orval';
export default defineConfig({
  petstore: {
    input: '../nudgeapi/openapi.json',
    output: {
        target: './src/lib/backend.ts',
        client: "swr"
    }
    
  },
});