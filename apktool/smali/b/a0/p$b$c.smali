.class public final Lb/a0/p$b$c;
.super Lb/a0/p$b;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lb/a0/p$b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lb/a0/p$b;-><init>()V

    return-void
.end method

.method public constructor <init>(Lb/a0/p$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lb/a0/p$b;-><init>()V

    return-void
.end method


# virtual methods
.method public toString()Ljava/lang/String;
    .locals 1

    const-string v0, "SUCCESS"

    return-object v0
.end method
