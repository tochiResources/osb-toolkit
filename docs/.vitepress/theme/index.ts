import type { Theme } from 'vitepress';
import DefaultTheme from 'vitepress/theme';

import BenchmarkChart from './components/BenchmarkChart.vue';
import BenchmarkResults from './components/BenchmarkResults.vue';
import OptimizationChart from './components/OptimizationChart.vue';
import OverallChart from './components/OverallChart.vue';

export default {
  extends: DefaultTheme,
  enhanceApp({ app }) {
    app.component('BenchmarkChart', BenchmarkChart);
    app.component('BenchmarkResults', BenchmarkResults);
    app.component('OptimizationChart', OptimizationChart);
    app.component('OverallChart', OverallChart);
  },
} satisfies Theme;
