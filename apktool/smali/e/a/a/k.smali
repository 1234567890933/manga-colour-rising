.class public Le/a/a/k;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic b:Le/a/a/j;


# direct methods
.method public constructor <init>(Le/a/a/j;)V
    .locals 0

    iput-object p1, p0, Le/a/a/k;->b:Le/a/a/j;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 1

    iget-object p1, p0, Le/a/a/k;->b:Le/a/a/j;

    iget-object p1, p1, Le/a/a/j;->W:Landroid/widget/RelativeLayout;

    invoke-virtual {p1}, Landroid/widget/RelativeLayout;->getVisibility()I

    move-result p1

    if-nez p1, :cond_0

    iget-object p1, p0, Le/a/a/k;->b:Le/a/a/j;

    .line 1
    invoke-virtual {p1}, Le/a/a/j;->y0()V

    goto :goto_0

    .line 2
    :cond_0
    iget-object p1, p0, Le/a/a/k;->b:Le/a/a/j;

    iget-object p1, p1, Le/a/a/j;->W:Landroid/widget/RelativeLayout;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Landroid/widget/RelativeLayout;->setVisibility(I)V

    iget-object p1, p0, Le/a/a/k;->b:Le/a/a/j;

    iget-object p1, p1, Le/a/a/j;->m0:Landroid/widget/ImageView;

    const v0, 0x7f0800ac

    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    iget-object p1, p0, Le/a/a/k;->b:Le/a/a/j;

    iget-object p1, p1, Le/a/a/j;->n0:Landroid/widget/TextView;

    new-instance v0, Le/a/a/k$a;

    invoke-direct {v0, p0}, Le/a/a/k$a;-><init>(Le/a/a/k;)V

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, Le/a/a/k;->b:Le/a/a/j;

    iget-object p1, p1, Le/a/a/j;->o0:Landroid/widget/TextView;

    new-instance v0, Le/a/a/k$b;

    invoke-direct {v0, p0}, Le/a/a/k$b;-><init>(Le/a/a/k;)V

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, Le/a/a/k;->b:Le/a/a/j;

    iget-object p1, p1, Le/a/a/j;->p0:Landroid/widget/TextView;

    new-instance v0, Le/a/a/k$c;

    invoke-direct {v0, p0}, Le/a/a/k$c;-><init>(Le/a/a/k;)V

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    :goto_0
    return-void
.end method
