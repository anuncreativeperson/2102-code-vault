from flask import Flask, request, jsonify

# AI generated slide code

def trial_division(n):
    factors = []
    factors.append(1)
# Handle 2 separately
    while n % 2 == 0:
        factors.append(2)
        n //= 2
# Check odd numbers up to sqrt(n)
    p = 3
    while p * p <= n:
        while n % p == 0:
            factors.append(p)
            n //= p
        p += 2
    if n > 1:
        factors.append(n)
    return factors

# Define the Flask app
app = Flask(__name__)

def home():
  return "Hello from Flask!"

@app.route('/', methods=['GET'])
def root():
  print(f"Hello at the root")
  return jsonify({'main endpoint':'Ack'})

@app.route('/submit', methods=['POST'])
def submit():
  data = request.json
  number = data.get('InInt')
  print(f"You entered: Number={number}")
  list = trial_division(number)


  return jsonify({'message': f'You sent number: {number} and factors until prime: {list}'})

if __name__ == '__main__':
  app.run(host='0.0.0.0', port=5000, debug=True)