<script setup lang="ts">
// Overall benchmark chart: each SDK's median slowdown against the fastest SDK
// across the completed scenarios and every operation (1.00x is fastest; lower
// is better). The podium bars are gold, silver and bronze, matching the crowns
// in the table. Usage in markdown: <OverallChart />
import {
    BarElement,
    CategoryScale,
    Chart as ChartJS,
    LinearScale,
    Tooltip,
    type ChartData,
    type ChartOptions,
} from 'chart.js';
import { useData } from 'vitepress';
import { computed } from 'vue';
import { Bar } from 'vue-chartjs';

import { benchmarks, themeColors } from '../benchmarks';

ChartJS.register(BarElement, CategoryScale, LinearScale, Tooltip);

const { isDark } = useData();
const overall = computed(() => benchmarks.overall);
const rows = computed(() => overall.value?.sdks ?? []);

const PODIUM = [
    { label: '1st', fill: '#f7c948', border: '#a16207' },
    { label: '2nd', fill: '#cbd5e1', border: '#64748b' },
    { label: '3rd', fill: '#cd7f32', border: '#78350f' },
] as const;

const chartData = computed<ChartData<'bar'>>(() => ({
    labels: rows.value.map(row => {
        const podium = row.rank >= 1 && row.rank <= 3 ? PODIUM[row.rank - 1] : undefined;
        return podium ? `${row.title} - ${podium.label}` : row.title;
    }),
    datasets: [
        {
            label: 'Overall median slowdown (x)',
            data: rows.value.map(row => row.slowdownRatio),
            backgroundColor: rows.value.map(row =>
                row.rank >= 1 && row.rank <= 3 ? PODIUM[row.rank - 1]!.fill : '#8b5cf6'
            ),
            borderColor: rows.value.map(row =>
                row.rank >= 1 && row.rank <= 3 ? PODIUM[row.rank - 1]!.border : '#6d28d9'
            ),
            borderWidth: 1,
        },
    ],
}));

const chartOptions = computed<ChartOptions<'bar'>>(() => {
    const colors = themeColors(isDark.value);
    return {
        indexAxis: 'y',
        responsive: true,
        maintainAspectRatio: false,
        animation: false,
        color: colors.text,
        plugins: {
            legend: { display: false },
            tooltip: {
                callbacks: {
                    label: item => `${item.parsed.x.toFixed(2)}x overall median slowdown`,
                    afterLabel: item => {
                        const row = rows.value[item.dataIndex];
                        return row ? `Rank #${row.rank}; 1.00x is fastest` : '';
                    },
                },
            },
        },
        scales: {
            x: {
                beginAtZero: true,
                grid: { color: colors.grid },
                ticks: { color: colors.muted, callback: value => `${Number(value).toFixed(1)}x` },
            },
            y: { grid: { display: false }, ticks: { color: colors.text } },
        },
    };
});

const height = computed(
    () => `${Math.max(180, 48 + rows.value.length * 30 + (rows.value.length - 1) * 10)}px`
);
</script>

<template>
    <div v-if="rows.length" class="overall-chart" :style="{ height }">
        <ClientOnly>
            <Bar :data="chartData" :options="chartOptions" />
        </ClientOnly>
    </div>
</template>

<style scoped>
.overall-chart {
    position: relative;
    margin: 16px 0 24px;
}
</style>
