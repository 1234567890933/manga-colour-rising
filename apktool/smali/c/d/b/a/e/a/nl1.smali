.class public final Lc/d/b/a/e/a/nl1;
.super Ljava/lang/Object;
.source ""


# instance fields
.field public final a:Lc/d/b/a/e/a/ul1;

.field public final b:Lc/d/b/a/e/a/ul1;

.field public final c:Lc/d/b/a/e/a/rl1;

.field public final d:Lc/d/b/a/e/a/tl1;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/rl1;Lc/d/b/a/e/a/tl1;Lc/d/b/a/e/a/ul1;Lc/d/b/a/e/a/ul1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/nl1;->c:Lc/d/b/a/e/a/rl1;

    iput-object p2, p0, Lc/d/b/a/e/a/nl1;->d:Lc/d/b/a/e/a/tl1;

    iput-object p3, p0, Lc/d/b/a/e/a/nl1;->a:Lc/d/b/a/e/a/ul1;

    if-nez p4, :cond_0

    sget-object p1, Lc/d/b/a/e/a/ul1;->e:Lc/d/b/a/e/a/ul1;

    iput-object p1, p0, Lc/d/b/a/e/a/nl1;->b:Lc/d/b/a/e/a/ul1;

    return-void

    :cond_0
    iput-object p4, p0, Lc/d/b/a/e/a/nl1;->b:Lc/d/b/a/e/a/ul1;

    return-void
.end method
