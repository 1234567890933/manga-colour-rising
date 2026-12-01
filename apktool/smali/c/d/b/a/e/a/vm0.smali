.class public final synthetic Lc/d/b/a/e/a/vm0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final b:Lc/d/b/a/e/a/wm0;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/wm0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/vm0;->b:Lc/d/b/a/e/a/wm0;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/vm0;->b:Lc/d/b/a/e/a/wm0;

    .line 1
    iget-object v1, v0, Lc/d/b/a/e/a/wm0;->b:Lc/d/b/a/e/a/xm0;

    .line 2
    iget-object v1, v1, Lc/d/b/a/e/a/xm0;->a:Lc/d/b/a/e/a/cn0;

    .line 3
    iget-object v0, v0, Lc/d/b/a/e/a/wm0;->a:Ljava/util/Map;

    invoke-virtual {v1, v0}, Lc/d/b/a/e/a/en0;->a(Ljava/util/Map;)V

    return-void
.end method
