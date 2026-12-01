.class public Lb/a0/y/t/n$a;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb/a0/y/t/n;->run()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic b:Lb/a0/y/t/s/c;

.field public final synthetic c:Lb/a0/y/t/n;


# direct methods
.method public constructor <init>(Lb/a0/y/t/n;Lb/a0/y/t/s/c;)V
    .locals 0

    iput-object p1, p0, Lb/a0/y/t/n$a;->c:Lb/a0/y/t/n;

    iput-object p2, p0, Lb/a0/y/t/n$a;->b:Lb/a0/y/t/s/c;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    iget-object v0, p0, Lb/a0/y/t/n$a;->b:Lb/a0/y/t/s/c;

    iget-object v1, p0, Lb/a0/y/t/n$a;->c:Lb/a0/y/t/n;

    iget-object v1, v1, Lb/a0/y/t/n;->e:Landroidx/work/ListenableWorker;

    invoke-virtual {v1}, Landroidx/work/ListenableWorker;->getForegroundInfoAsync()Lc/d/c/a/a/a;

    move-result-object v1

    invoke-virtual {v0, v1}, Lb/a0/y/t/s/c;->m(Lc/d/c/a/a/a;)Z

    return-void
.end method
