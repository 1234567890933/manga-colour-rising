.class public final Lc/d/b/a/e/a/cn2;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/am2;


# instance fields
.field public final synthetic a:Lc/d/b/a/e/a/fn2;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/fn2;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/cn2;->a:Lc/d/b/a/e/a/fn2;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Z)V
    .locals 0

    if-eqz p1, :cond_0

    iget-object p1, p0, Lc/d/b/a/e/a/cn2;->a:Lc/d/b/a/e/a/fn2;

    .line 1
    invoke-virtual {p1}, Lc/d/b/a/e/a/fn2;->d()V

    return-void

    .line 2
    :cond_0
    iget-object p1, p0, Lc/d/b/a/e/a/cn2;->a:Lc/d/b/a/e/a/fn2;

    invoke-static {p1}, Lc/d/b/a/e/a/fn2;->c(Lc/d/b/a/e/a/fn2;)V

    return-void
.end method
