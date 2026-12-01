.class public final Lc/d/b/a/f/b/c3;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:J

.field public final synthetic c:Lc/d/b/a/f/b/a;


# direct methods
.method public constructor <init>(Lc/d/b/a/f/b/a;J)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/f/b/c3;->c:Lc/d/b/a/f/b/a;

    iput-wide p2, p0, Lc/d/b/a/f/b/c3;->b:J

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget-object v0, p0, Lc/d/b/a/f/b/c3;->c:Lc/d/b/a/f/b/a;

    iget-wide v1, p0, Lc/d/b/a/f/b/c3;->b:J

    .line 1
    invoke-virtual {v0, v1, v2}, Lc/d/b/a/f/b/a;->x(J)V

    return-void
.end method
