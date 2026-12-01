.class public final Lb/a0/y/t/s/a$i;
.super Ljava/lang/Object;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lb/a0/y/t/s/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "i"
.end annotation


# static fields
.field public static final c:Lb/a0/y/t/s/a$i;


# instance fields
.field public volatile a:Ljava/lang/Thread;

.field public volatile b:Lb/a0/y/t/s/a$i;


# direct methods
.method public static constructor <clinit>()V
    .locals 2

    new-instance v0, Lb/a0/y/t/s/a$i;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lb/a0/y/t/s/a$i;-><init>(Z)V

    sput-object v0, Lb/a0/y/t/s/a$i;->c:Lb/a0/y/t/s/a$i;

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget-object v0, Lb/a0/y/t/s/a;->g:Lb/a0/y/t/s/a$b;

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v1

    invoke-virtual {v0, p0, v1}, Lb/a0/y/t/s/a$b;->e(Lb/a0/y/t/s/a$i;Ljava/lang/Thread;)V

    return-void
.end method

.method public constructor <init>(Z)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method
