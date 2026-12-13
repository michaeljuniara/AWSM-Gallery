
const bar = document.getElementById('bar-chart');
const doughnut = document.getElementById('donut-chart');

// let barData = 

//berusaha mendapatkan data pada 
// const request = new Request();
// const response = fetch("http://localhost:8080/tags/n-of-pics-of-all-tags");
// const data = ;
// // const data  = request.json();
// console.log(data);

async function start() {
    const response = await fetch("/tags/n-of-pics-of-all-tags", {
        method: "GET",
    });
    
    const data =  await response.json();
    console.log(data);
    console.log(response);
    
    console.log(data[0]);

    new Chart(bar, {
        type: 'bar',
        data: {
        labels: data.map(row => row.name),
        datasets: [{
            label: '# of Pics',
            // data: [90, 19, 3],
            data: data.map(row => row.nOfPics),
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
        labels: data.map(row => row.name),
        datasets: [{
            label: '# of Pics',
            data: data.map(row => row.nOfPics),
            borderWidth: 1
        }]
        },
        options: {
            indexAxis: 'y',
        }
    });
}

start();