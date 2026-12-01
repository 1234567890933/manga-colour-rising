.class public final Lc/d/b/a/e/a/xm1;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Lc/d/b/a/e/a/cn1;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/cn1;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/xm1;->b:Lc/d/b/a/e/a/cn1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget-object v0, p0, Lc/d/b/a/e/a/xm1;->b:Lc/d/b/a/e/a/cn1;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/cn1;->e:Lc/d/b/a/e/a/wm1;

    .line 2
    iget-object v1, v0, Lc/d/b/a/e/a/wm1;->b:Lc/d/b/a/e/a/fn1;

    new-instance v2, Lc/d/b/a/e/a/gn1;

    invoke-direct {v2, v0}, Lc/d/b/a/e/a/gn1;-><init>(Lc/d/b/a/e/a/wm1;)V

    invoke-virtual {v1, v2}, Lc/d/b/a/e/a/fn1;->a(Lc/d/b/a/e/a/en1;)V

    return-void
.end method
