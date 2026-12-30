#include<iostream>

struct Data 
{
  std::string name;
  int id,password;
  double balance;
};

struct Node 
{
  Node *right,*left;
  Data *data;
  int height;
};

bool checker(Node *node){return !node;}
int height(Node *node){return !checker(node)?node->height:0;}
int balance_factor(Node *node){return !checker(node)?(height(node->left))-(height(node->right)):0;}
void update_height(Node *node){node->height=1+std::max((height(node->left)),(height(node->right)));}

Node *rotate_right(Node *y)
{
  Node *x=y->left;
  Node *t2=x->right;
  x->right=y;
  y->left=t2;
  update_height(y);
  update_height(x);
  return x;
}

Node *rotate_left(Node *x)
{
  Node *y=x->right;
  Node *t2=y->left;
  y->left=x;
  x->right=t2;
  update_height(x);
  update_height(x);
  return y;
}


