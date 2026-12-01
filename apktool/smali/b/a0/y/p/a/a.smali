.class public Lb/a0/y/p/a/a;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Lb/a0/y/s/p;

.field public final synthetic c:Lb/a0/y/p/a/b;


# direct methods
.method public constructor <init>(Lb/a0/y/p/a/b;Lb/a0/y/s/p;)V
    .locals 0

    iput-object p1, p0, Lb/a0/y/p/a/a;->c:Lb/a0/y/p/a/b;

    iput-object p2, p0, Lb/a0/y/p/a/a;->b:Lb/a0/y/s/p;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 6

    invoke-static {}, Lb/a0/m;->c()Lb/a0/m;

    move-result-object v0

    sget-object v1, Lb/a0/y/p/a/b;->d:Ljava/lang/String;

    const/4 v2, 0x1

    new-array v3, v2, [Ljava/lang/Object;

    iget-object v4, p0, Lb/a0/y/p/a/a;->b:Lb/a0/y/s/p;

    iget-object v4, v4, Lb/a0/y/s/p;->a:Ljava/lang/String;

    const/4 v5, 0x0

    aput-object v4, v3, v5

    const-string v4, "Scheduling work %s"

    invoke-static {v4, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    new-array v4, v5, [Ljava/lang/Throwable;

    invoke-virtual {v0, v1, v3, v4}, Lb/a0/m;->a(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Throwable;)V

    iget-object v0, p0, Lb/a0/y/p/a/a;->c:Lb/a0/y/p/a/b;

    iget-object v0, v0, Lb/a0/y/p/a/b;->a:Lb/a0/y/p/a/c;

    new-array v1, v2, [Lb/a0/y/s/p;

    iget-object v2, p0, Lb/a0/y/p/a/a;->b:Lb/a0/y/s/p;

    aput-object v2, v1, v5

    invoke-virtual {v0, v1}, Lb/a0/y/p/a/c;->c([Lb/a0/y/s/p;)V

    return-void
.end method
