.class public final synthetic Lc/d/b/a/e/a/ce0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final b:Lc/d/b/a/e/a/fe0;

.field public final c:Lc/d/b/a/e/a/eg0;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/fe0;Lc/d/b/a/e/a/eg0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/ce0;->b:Lc/d/b/a/e/a/fe0;

    iput-object p2, p0, Lc/d/b/a/e/a/ce0;->c:Lc/d/b/a/e/a/eg0;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/ce0;->b:Lc/d/b/a/e/a/fe0;

    iget-object v1, p0, Lc/d/b/a/e/a/ce0;->c:Lc/d/b/a/e/a/eg0;

    .line 1
    invoke-virtual {v0, v1}, Lc/d/b/a/e/a/fe0;->f(Lc/d/b/a/e/a/eg0;)V

    return-void
.end method
