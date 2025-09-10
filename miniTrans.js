let list = {
  US: 170,
  UK: 140,
  CN: 70,
  AZ: 80,
  AU: 110,
  JP: 130,
  AR: 50,
  VN: 60,
};
let oa = [];
Object.keys(list).map((country) => {
  list[country] -= 100;
  oa.push({
    country: country,
    amount: list[country],
  });
});

oa.sort((a, b) => {
  return a.amount - b.amount;
});

console.log(oa);

let left = 0;
let right = oa.length - 1;
while (left < right) {
  if (oa[left].amount >= 0 || oa[right].amount <= 0) {
    break;
  }
  if (oa[left].amount + oa[right].amount >= 0) {
    const transferAmount = -oa[left].amount;
    oa[right].amount = oa[right].amount + oa[left].amount;
    oa[left].amount = 0;
    console.log(
      `${oa[right].country} transfer ${transferAmount} to ${oa[left].country}`
    );
    left++;
  } else {
    const current = oa[right].amount;
    oa[left].amount = oa[right].amount + oa[left].amount;
    oa[right].amount = 0;
    console.log(
      `${oa[right].country} transfer ${current} to ${oa[left].country}`
    );
    right--;
  }
}
