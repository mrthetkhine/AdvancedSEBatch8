
let plays ={
  "hamlet": {"name": "Hamlet", "type": "tragedy"},
  "as-like": {"name": "As You Like It", "type": "comedy"},
  "othello": {"name": "Othello", "type": "tragedy"}
}
let invoices = {
  "customer": "BigCo",
  "performances": [
    {
      "playID": "hamlet",
      "audience": 55
    },
    {
      "playID": "as-like",
      "audience": 35
    },
    {
      "playID": "othello",
      "audience": 40
    }
  ]
};
class Play
{
  constructor(name,audience)
  {
    this.name =name;
    this.audience = audience;
  }
  computeAmount()
  {

  }
  computeVolumeCredit()
  {
    let volumeCredits=0;
    volumeCredits += Math.max(this.audience - 30, 0);
    return volumeCredits;
  }
  result()
  {
    let amount = this.computeAmount();
    return ` ${this.name}: ${format(amount/100)} (${this.audience} seats)\n`
  }
}
class ComedyPlay extends Play
{
  constructor(name,audience)
  {
    super(name,audience)
  }
  computeAmount()
  {
    let amount = 30000;
      if (this.audience > 20) {
        amount += 10000 + 500 * (this.audience - 20);
      }
    amount += 300 * this.audience;
    return amount;
  }
  computeVolumeCredit()
  {
    // add extra credit for every ten comedy attendees
    let volumeCredits = super.computeVolumeCredit();
    volumeCredits += Math.floor(this.audience / 5);
    return volumeCredits;
  }
}
class TragedyPlay extends Play
{
  constructor(name,audience)
  {
    super(name,audience)
  }
  computeAmount()
  {
    let amount = 40000;
    if (this.audience > 30) {
      amount += 1000 * (this.audience - 30);
    }
    return amount;
  }
  
}
const format = new Intl.NumberFormat("en-US",
        { style: "currency", currency: "USD",
            minimumFractionDigits: 2 }).format;

function createPlay(play,pref)
{
  if(play.type =='comedy')
  {
    return new ComedyPlay(play.name,pref.audience);
  }
  else if(play.type=='tragedy')
  {
    return new TragedyPlay(play.name,pref.audience);
  }
}
function statement (invoice, plays) {
    let totalAmount = 0;
    let volumeCredits = 0;
    let result = `Statement for ${invoice.customer}\n`;
    
    for (let perf of invoice.performances) {
        const play = plays[perf.playID];
        let playObj = createPlay(play,perf); 
        let thisAmount = playObj.computeAmount();
        // add volume credits
        volumeCredits += playObj.computeVolumeCredit();
        // print line for this order
        result += playObj.result();
        totalAmount += thisAmount;
    }
    result += `Amount owed is ${format(totalAmount/100)}\n`;
    result += `You earned ${volumeCredits} credits\n`;
    return result;
}

let result = statement(invoices, plays);
console.log(result);

