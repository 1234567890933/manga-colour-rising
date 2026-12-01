.class public final Lc/d/b/b/t/n;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lb/i/j/k;


# instance fields
.field public final synthetic a:Lc/d/b/b/t/p;

.field public final synthetic b:Lc/d/b/b/t/q;


# direct methods
.method public constructor <init>(Lc/d/b/b/t/p;Lc/d/b/b/t/q;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/b/t/n;->a:Lc/d/b/b/t/p;

    iput-object p2, p0, Lc/d/b/b/t/n;->b:Lc/d/b/b/t/q;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Landroid/view/View;Lb/i/j/a0;)Lb/i/j/a0;
    .locals 3

    iget-object v0, p0, Lc/d/b/b/t/n;->a:Lc/d/b/b/t/p;

    new-instance v1, Lc/d/b/b/t/q;

    iget-object v2, p0, Lc/d/b/b/t/n;->b:Lc/d/b/b/t/q;

    invoke-direct {v1, v2}, Lc/d/b/b/t/q;-><init>(Lc/d/b/b/t/q;)V

    invoke-interface {v0, p1, p2, v1}, Lc/d/b/b/t/p;->a(Landroid/view/View;Lb/i/j/a0;Lc/d/b/b/t/q;)Lb/i/j/a0;

    move-result-object p1

    return-object p1
.end method
