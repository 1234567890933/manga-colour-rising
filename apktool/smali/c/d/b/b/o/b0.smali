.class public Lc/d/b/b/o/b0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic b:I

.field public final synthetic c:Lc/d/b/b/o/c0;


# direct methods
.method public constructor <init>(Lc/d/b/b/o/c0;I)V
    .locals 0

    iput-object p1, p0, Lc/d/b/b/o/b0;->c:Lc/d/b/b/o/c0;

    iput p2, p0, Lc/d/b/b/o/b0;->b:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 2

    iget p1, p0, Lc/d/b/b/o/b0;->b:I

    iget-object v0, p0, Lc/d/b/b/o/b0;->c:Lc/d/b/b/o/c0;

    .line 1
    iget-object v0, v0, Lc/d/b/b/o/c0;->c:Lc/d/b/b/o/g;

    .line 2
    iget-object v0, v0, Lc/d/b/b/o/g;->Y:Lc/d/b/b/o/s;

    .line 3
    iget v0, v0, Lc/d/b/b/o/s;->c:I

    invoke-static {p1, v0}, Lc/d/b/b/o/s;->l(II)Lc/d/b/b/o/s;

    move-result-object p1

    iget-object v0, p0, Lc/d/b/b/o/b0;->c:Lc/d/b/b/o/c0;

    .line 4
    iget-object v0, v0, Lc/d/b/b/o/c0;->c:Lc/d/b/b/o/g;

    .line 5
    iget-object v0, v0, Lc/d/b/b/o/g;->X:Lc/d/b/b/o/a;

    .line 6
    iget-object v1, v0, Lc/d/b/b/o/a;->b:Lc/d/b/b/o/s;

    invoke-virtual {p1, v1}, Lc/d/b/b/o/s;->f(Lc/d/b/b/o/s;)I

    move-result v1

    if-gez v1, :cond_0

    iget-object p1, v0, Lc/d/b/b/o/a;->b:Lc/d/b/b/o/s;

    goto :goto_0

    :cond_0
    iget-object v1, v0, Lc/d/b/b/o/a;->c:Lc/d/b/b/o/s;

    invoke-virtual {p1, v1}, Lc/d/b/b/o/s;->f(Lc/d/b/b/o/s;)I

    move-result v1

    if-lez v1, :cond_1

    iget-object p1, v0, Lc/d/b/b/o/a;->c:Lc/d/b/b/o/s;

    .line 7
    :cond_1
    :goto_0
    iget-object v0, p0, Lc/d/b/b/o/b0;->c:Lc/d/b/b/o/c0;

    .line 8
    iget-object v0, v0, Lc/d/b/b/o/c0;->c:Lc/d/b/b/o/g;

    .line 9
    invoke-virtual {v0, p1}, Lc/d/b/b/o/g;->B0(Lc/d/b/b/o/s;)V

    iget-object p1, p0, Lc/d/b/b/o/b0;->c:Lc/d/b/b/o/c0;

    .line 10
    iget-object p1, p1, Lc/d/b/b/o/c0;->c:Lc/d/b/b/o/g;

    .line 11
    sget-object v0, Lc/d/b/b/o/g$e;->b:Lc/d/b/b/o/g$e;

    invoke-virtual {p1, v0}, Lc/d/b/b/o/g;->C0(Lc/d/b/b/o/g$e;)V

    return-void
.end method
