.class public Lc/d/b/b/h/d;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic b:Lc/d/b/b/h/e;


# direct methods
.method public constructor <init>(Lc/d/b/b/h/e;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/b/h/d;->b:Lc/d/b/b/h/e;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 3

    check-cast p1, Lc/d/b/b/h/b;

    invoke-virtual {p1}, Lc/d/b/b/h/b;->getItemData()Lb/b/h/i/i;

    move-result-object p1

    iget-object v0, p0, Lc/d/b/b/h/d;->b:Lc/d/b/b/h/e;

    .line 1
    iget-object v1, v0, Lc/d/b/b/h/e;->A:Lb/b/h/i/g;

    .line 2
    iget-object v0, v0, Lc/d/b/b/h/e;->z:Lc/d/b/b/h/f;

    const/4 v2, 0x0

    .line 3
    invoke-virtual {v1, p1, v0, v2}, Lb/b/h/i/g;->s(Landroid/view/MenuItem;Lb/b/h/i/m;I)Z

    move-result v0

    if-nez v0, :cond_0

    const/4 v0, 0x1

    invoke-virtual {p1, v0}, Lb/b/h/i/i;->setChecked(Z)Landroid/view/MenuItem;

    :cond_0
    return-void
.end method
