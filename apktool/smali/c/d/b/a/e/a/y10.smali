.class public final synthetic Lc/d/b/a/e/a/y10;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/is1;


# instance fields
.field public final a:Lc/d/b/a/e/a/b20;

.field public final b:Lc/d/b/a/e/a/xh1;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/b20;Lc/d/b/a/e/a/xh1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/y10;->a:Lc/d/b/a/e/a/b20;

    iput-object p2, p0, Lc/d/b/a/e/a/y10;->b:Lc/d/b/a/e/a/xh1;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;
    .locals 4

    iget-object v0, p0, Lc/d/b/a/e/a/y10;->a:Lc/d/b/a/e/a/b20;

    iget-object v1, p0, Lc/d/b/a/e/a/y10;->b:Lc/d/b/a/e/a/xh1;

    check-cast p1, Lc/d/b/a/e/a/xh;

    .line 1
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    iput-object v1, p1, Lc/d/b/a/e/a/xh;->j:Lc/d/b/a/e/a/xh1;

    iget-object v0, v0, Lc/d/b/a/e/a/b20;->h:Lc/d/b/a/e/a/hs0;

    .line 2
    new-instance v1, Lc/d/b/a/e/a/as0;

    invoke-direct {v1, p1}, Lc/d/b/a/e/a/as0;-><init>(Lc/d/b/a/e/a/xh;)V

    iget-object v2, v0, Lc/d/b/a/e/a/hs0;->b:Lc/d/b/a/e/a/pr0;

    .line 3
    new-instance v3, Lc/d/b/a/e/a/bs0;

    invoke-direct {v3, v2}, Lc/d/b/a/e/a/bs0;-><init>(Lc/d/b/a/e/a/pr0;)V

    .line 4
    new-instance v2, Lc/d/b/a/e/a/cs0;

    invoke-direct {v2, v0}, Lc/d/b/a/e/a/cs0;-><init>(Lc/d/b/a/e/a/hs0;)V

    invoke-virtual {v0, p1, v3, v2, v1}, Lc/d/b/a/e/a/hs0;->a(Lc/d/b/a/e/a/xh;Lc/d/b/a/e/a/gs0;Lc/d/b/a/e/a/gs0;Lc/d/b/a/e/a/is1;)Lc/d/b/a/e/a/ct1;

    move-result-object p1

    return-object p1
.end method
