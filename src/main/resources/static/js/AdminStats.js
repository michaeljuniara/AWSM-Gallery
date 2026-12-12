
const bar = document.getElementById('bar-chart');
const doughnut = document.getElementById('donut-chart');

// let barData = 

//berusaha mendapatkan data pada 
// const request = new Request("http://localhost:8080/n-of-pics-of-all-tags");

// const data = JSON.parse(request);

// console.log(data);

new Chart(bar, {
    type: 'bar',
    data: {
    labels: ['Politics', 'Religion', 'Entertainment'],
    datasets: [{
        label: '# of Pics',
        data: [90, 19, 3],
        borderWidth: 1
    }]
    },
    options: {
        indexAxis: 'y',
        scales: {
            
            y: {
            beginAtZero: true
            }
        }
    }
});

new Chart(doughnut, {
    type: 'doughnut',
    data: {
    labels: ['Politics', 'Religion', 'Entertainment'],
    datasets: [{
        label: '# of Pics',
        data: [90, 19, 3],
        borderWidth: 1
    }]
    },
    options: {
        indexAxis: 'y',
    }
});
