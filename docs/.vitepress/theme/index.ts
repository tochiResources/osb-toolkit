import type { Theme } from 'vitepress';
import DefaultTheme from 'vitepress/theme';
import BenchmarkChart from './components/BenchmarkChart.vue';
import BenchmarkResults from './components/BenchmarkResults.vue';

export default {
  extends: DefaultTheme,
  enhanceApp({ app }) {
    app.component('BenchmarkChart', BenchmarkChart);
    app.component('BenchmarkResults', BenchmarkResults);
  },
} satisfies Theme;
