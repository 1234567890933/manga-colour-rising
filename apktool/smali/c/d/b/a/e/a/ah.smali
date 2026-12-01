.class public final Lc/d/b/a/e/a/ah;
.super Lc/d/b/a/e/a/fl;
.source ""


# instance fields
.field public final synthetic b:Lc/d/b/a/a/z/a/d;


# direct methods
.method public constructor <init>(Lc/d/b/a/a/z/a/d;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/ah;->b:Lc/d/b/a/a/z/a/d;

    invoke-direct {p0}, Lc/d/b/a/e/a/fl;-><init>()V

    return-void
.end method


# virtual methods
.method public final K(Ljava/lang/String;Ljava/lang/String;)V
    .locals 3

    new-instance v0, Lc/d/b/a/a/a0/a;

    new-instance v1, Lc/d/b/a/e/a/o1;

    const/4 v2, 0x0

    invoke-direct {v1, p1, v2}, Lc/d/b/a/e/a/o1;-><init>(Ljava/lang/String;Landroid/os/Bundle;)V

    invoke-direct {v0, v1}, Lc/d/b/a/a/a0/a;-><init>(Lc/d/b/a/e/a/o1;)V

    .line 1
    sget-object p1, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object p1, p1, Lc/d/b/a/e/a/ct2;->i:Ljava/util/WeakHashMap;

    .line 2
    invoke-virtual {p1, v0, p2}, Ljava/util/WeakHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object p1, p0, Lc/d/b/a/e/a/ah;->b:Lc/d/b/a/a/z/a/d;

    invoke-virtual {p1, v0}, Lc/d/b/a/a/z/a/d;->b(Lc/d/b/a/a/a0/a;)V

    return-void
.end method

.method public final S(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 2

    new-instance v0, Lc/d/b/a/a/a0/a;

    new-instance v1, Lc/d/b/a/e/a/o1;

    invoke-direct {v1, p1, p3}, Lc/d/b/a/e/a/o1;-><init>(Ljava/lang/String;Landroid/os/Bundle;)V

    invoke-direct {v0, v1}, Lc/d/b/a/a/a0/a;-><init>(Lc/d/b/a/e/a/o1;)V

    .line 1
    sget-object p1, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object p1, p1, Lc/d/b/a/e/a/ct2;->i:Ljava/util/WeakHashMap;

    .line 2
    invoke-virtual {p1, v0, p2}, Ljava/util/WeakHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object p1, p0, Lc/d/b/a/e/a/ah;->b:Lc/d/b/a/a/z/a/d;

    invoke-virtual {p1, v0}, Lc/d/b/a/a/z/a/d;->b(Lc/d/b/a/a/a0/a;)V

    return-void
.end method

.method public final w(Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/ah;->b:Lc/d/b/a/a/z/a/d;

    invoke-virtual {v0, p1}, Lc/d/b/a/a/z/a/d;->a(Ljava/lang/String;)V

    return-void
.end method
